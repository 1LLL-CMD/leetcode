#include<bits/stdc++.h>
#include<iostream>
using namespace std;
class Solution{
    public:
    vector<int>twoSum(vector<int>& nums,int target){
    map<int,int>myMap;
    for(int i=0;i<nums.size();i++)
    {
      if(myMap.find(target-nums[i])!=myMap.end())
        return{myMap[target-nums[i]],i};
      else
        myMap.insert({nums[i],i});
    }
    return {};
    }
};

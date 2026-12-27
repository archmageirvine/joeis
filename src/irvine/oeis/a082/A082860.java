package irvine.oeis.a082;

import irvine.math.z.Z;

/**
 * A082860 Array A(x,y): the least common supertree (union) of the binary trees x and y, (x,y) running as (0,0),(1,0),(0,1),(2,0),(1,1),(0,2) and each index referring to a binary tree encoded by A014486(j).
 * @author Gregory Morse
 */
public class A082860 extends A082858 {

  @Override
  protected Z combine(final Z x, final Z y) {
    return x.or(y);
  }
}

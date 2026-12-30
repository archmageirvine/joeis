package irvine.oeis.a268;

import irvine.math.function.Functions;
import irvine.math.z.Z;
import irvine.oeis.a269.A269158;
import irvine.oeis.triangle.LambdaTriangle;

/**
 * A268931 Square array: A(i,j) = F(A065091(i),A065091(j)), where F(a,b) is the dyadic function defined in A269158. Array is read by descending antidiagonals as A(1,1), A(1,2), A(2,1), A(1,3), A(2,2), A(3,1), ...
 * @author Gregory Morse
 */
public class A268931 extends LambdaTriangle {

  /** Construct the sequence. */
  public A268931() {
    super(1, (n, k) -> Z.valueOf(A269158.f(Functions.PRIME.l(k + 2), Functions.PRIME.l(n - k + 2))));
  }
}

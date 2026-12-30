package irvine.oeis.a178;

import irvine.math.function.Functions;
import irvine.oeis.triangle.LambdaTriangle;

/**
 * A178518 Triangle read by rows: T(n,k) is the number of permutations p of {1,2,...,n} having genus 0 and such that p(1)=k (see first comment for definition of genus).
 * @author Gregory Morse
 */
public class A178518 extends LambdaTriangle {

  /** Construct the sequence. */
  public A178518() {
    super(1, 1, 1, (n, k) -> k == 1
      ? Functions.CATALAN.z(n - 1)
      : Functions.CATALAN.z(n - k + 1).multiply(Functions.CATALAN.z(k - 2)));
  }
}

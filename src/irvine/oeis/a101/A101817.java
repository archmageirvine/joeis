package irvine.oeis.a101;

import irvine.math.function.Functions;
import irvine.oeis.triangle.LambdaTriangle;

/**
 * A101817 Triangle read by rows: T(n,h) = number of functions f:{1,2,...,n}-&gt;{1,2,...,n} such that |Image(f)|=h; h=1,2,...,n, n=1,2,3,... . Essentially A090657, but without zeros.
 * @author Gregory Morse
 */
public class A101817 extends LambdaTriangle {

  /** Construct the sequence. */
  public A101817() {
    super(1, 1, 1, (n, k) -> Functions.STIRLING2.z(n, k).multiply(Functions.FALLING_FACTORIAL.z(n, k)));
  }
}

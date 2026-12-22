package irvine.oeis.a349;

import irvine.math.function.Functions;
import irvine.math.z.Integers;
import irvine.math.z.Z;
import irvine.oeis.triangle.BoundedLambdaTriangle;

/**
 * A349782 Triangle read by rows, T(n, k) = Sum_{j=0..k} |Stirling1(n, j)|.
 * @author Gregory Morse
 */
public class A349782 extends BoundedLambdaTriangle {

  /** Construct the sequence. */
  public A349782() {
    super(0, 0, 0, (n, k) ->
      Integers.SINGLETON.sum(0, k, j -> Functions.STIRLING1.z(Z.valueOf(n), Z.valueOf(j)).abs()));
  }
}

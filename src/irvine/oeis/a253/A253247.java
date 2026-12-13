package irvine.oeis.a253;

import irvine.math.z.QuadraticFibonacci;
import irvine.math.z.Z;
import irvine.oeis.LambdaSequence;

/**
 * A253247 Pisano period of A006190(n^2) divided by Pisano period of A006190(n).
 * @author Gregory Morse
 */
public class A253247 extends LambdaSequence {

  /** Construct the sequence. */
  public A253247() {
    super(1, n -> QuadraticFibonacci.periodGrowth(3, Z.valueOf(n)));
  }
}

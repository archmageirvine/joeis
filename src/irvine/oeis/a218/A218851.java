package irvine.oeis.a218;

import irvine.math.cr.CR;
import irvine.math.z.Z;
import irvine.oeis.LambdaSequence;

/**
 * A218851 a(n) = 2*floor((n + sin(n)/(2*sin(1/2))) * log(n)) + 1.
 * @author Gregory Morse
 */
public class A218851 extends LambdaSequence {

  /** Construct the sequence. */
  public A218851() {
    super(1, n -> n == 1 ? Z.ONE : CR.valueOf(n).sin().divide(CR.HALF.sin().multiply(2)).add(n).multiply(CR.valueOf(n).log()).floor().multiply2().add(1));
  }
}

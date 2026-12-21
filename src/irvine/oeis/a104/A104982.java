package irvine.oeis.a104;

import irvine.math.z.Z;
import irvine.oeis.LambdaSequence;

/**
 * A104982 Column 3 of triangle A104980, omitting leading zeros.
 * @author Gregory Morse
 */
public class A104982 extends A104981 {

  /** Construct the sequence. */
  public A104982() {
    super(new LambdaSequence(0, n -> n == 0 ? Z.ONE : Z.ZERO), 3);
  }
}

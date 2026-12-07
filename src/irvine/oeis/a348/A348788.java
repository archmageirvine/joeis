package irvine.oeis.a348;

import irvine.math.z.Z;
import irvine.oeis.FilterSequence;
import irvine.oeis.a347.A347113;

/**
 * A348788 Values of A347113(k) for k in A348787.
 * @author Gregory Morse
 */
public class A348788 extends FilterSequence {

  /** Construct the sequence. */
  public A348788() {
    super(1, new A347113(),
      (k, v) -> v.multiply(9).compareTo(Z.valueOf(8L * k)) > 0 && v.multiply(4).compareTo(Z.valueOf(5L * k)) < 0);
  }
}

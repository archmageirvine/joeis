package irvine.oeis.a100;

import irvine.math.z.Z;
import irvine.oeis.FilterSequence;
import irvine.oeis.a000.A000040;
import irvine.oeis.a005.A005811;

/**
 * A100726 Prime numbers whose binary representations are split into a maximum of 7 runs.
 * @author Gregory Morse
 */
public class A100726 extends FilterSequence {

  /** Construct the sequence. */
  public A100726() {
    this(new A005811());
  }

  private A100726(final A005811 runs) {
    super(1, new A000040(), p -> runs.a(p).compareTo(Z.SEVEN) <= 0);
  }
}

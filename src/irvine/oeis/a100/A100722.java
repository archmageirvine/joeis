package irvine.oeis.a100;

import irvine.math.z.Z;
import irvine.oeis.FilterSequence;
import irvine.oeis.a000.A000040;
import irvine.oeis.a005.A005811;

/**
 * A100722 Prime numbers whose binary representations are split into exactly five runs.
 * @author Gregory Morse
 */
public class A100722 extends FilterSequence {

  /** Construct the sequence. */
  public A100722() {
    this(new A005811());
  }

  private A100722(final A005811 runs) {
    super(1, new A000040(), p -> runs.a(p).equals(Z.FIVE));
  }
}

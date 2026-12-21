package irvine.oeis.a100;

import irvine.math.z.Z;
import irvine.oeis.FilterSequence;
import irvine.oeis.a000.A000040;
import irvine.oeis.a005.A005811;

/**
 * A100723 Prime numbers whose binary representations are split into exactly seven runs.
 * @author Gregory Morse
 */
public class A100723 extends FilterSequence {

  /** Construct the sequence. */
  public A100723() {
    this(new A005811());
  }

  private A100723(final A005811 runs) {
    super(1, new A000040(), p -> runs.a(p).equals(Z.SEVEN));
  }
}

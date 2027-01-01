package irvine.oeis.a355;

import irvine.math.function.Functions;
import irvine.oeis.FilterSequence;
import irvine.oeis.a000.A000027;

/**
 * A355177 Numbers k such that omega(k^2 - 1) = omega(k) where omega(k) = A001221(k).
 * @author Gregory Morse
 */
public class A355177 extends FilterSequence {

  /** Construct the sequence. */
  public A355177() {
    super(1, new A000027().skip(1), k -> Functions.OMEGA.i(k) == Functions.OMEGA.i(k.square().subtract(1)));
  }
}

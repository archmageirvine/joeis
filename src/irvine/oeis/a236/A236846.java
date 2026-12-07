package irvine.oeis.a236;

import irvine.oeis.BinaryRemultiplicationSequence;

/**
 * A236846 Least inverse of A234742: a(n) = minimal k such that when it is remultiplied "upwards", from GF(2)[X] to N, the result is n, and 0 if no such k exists.
 * N, the result is n, and 0 if no such k exists.
 * @author Gregory Morse
 */
public class A236846 extends BinaryRemultiplicationSequence {

  /** Construct the sequence. */
  public A236846() {
    super(true, Statistic.MINIMUM);
  }
}

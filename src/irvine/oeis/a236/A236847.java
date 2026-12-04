package irvine.oeis.a236;

import irvine.oeis.BinaryRemultiplicationSequence;

/**
 * A236847 Greatest inverse of A234742: a(n) = maximal k such that when it is remultiplied "upwards", from GF(2)[X] to N, the result is n, and 0 if no such k exists.
 * to N, the result is n, and 0 if no such k exists.
 * @author Gregory Morse
 */
public class A236847 extends BinaryRemultiplicationSequence {

  /** Construct the sequence. */
  public A236847() {
    super(true, Statistic.MAXIMUM);
  }
}

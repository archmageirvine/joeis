package irvine.oeis.a270;

import irvine.math.z.InverseEuler;
import irvine.oeis.FilterSequence;
import irvine.oeis.a002.A002174;

/**
 * A270266 Numbers that are values of the reduced totient function (A002174) but not of the totient function (A002202).
 * @author Gregory Morse
 */
public class A270266 extends FilterSequence {

  /** Construct the sequence. */
  public A270266() {
    super(new A002174(), n -> InverseEuler.inversePhi(n).isEmpty());
  }
}

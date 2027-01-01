package irvine.oeis.a316;

import irvine.oeis.Combiner;
import irvine.oeis.FilterPositionSequence;
import irvine.oeis.a006.A006666;
import irvine.oeis.a006.A006667;

/**
 * A316783 Seed values of hailstone sequences for which, by the time they first reach 1, the ratio of odd terms to even terms is exactly 1/2. (The seed value itself is included in the ratio calculation.).
 * @author Gregory Morse
 */
public class A316783 extends FilterPositionSequence {

  /** Construct the sequence. */
  public A316783() {
    super(1, 1, new Combiner(1, new A006666(), new A006667(), (h, t) -> h.subtract(t.multiply2())), 2);
  }
}

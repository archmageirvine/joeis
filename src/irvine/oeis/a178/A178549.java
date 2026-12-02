package irvine.oeis.a178;

import irvine.oeis.a070.A070866;
import irvine.oeis.transform.SimpleTransformSequence;

/**
 * A178549 a(n) is a composite number at the start of an interval of consecutive integers, ending in a prime, and non-overlapping with and at least as long as the interval addressed by a(n-1).
 * @author Gregory Morse
 */
public class A178549 extends SimpleTransformSequence {

  /** Construct the sequence. */
  public A178549() {
    super(1, new A070866().skip(1), u -> u.add(1));
  }
}

package irvine.oeis.a354;

import irvine.math.z.Z;
import irvine.oeis.FilterPositionSequence;

/**
 * A354994 Numbers k such that A344005(d) &lt; A344005(k) for all proper divisors d of k.
 * @author Gregory Morse
 */
public class A354994 extends FilterPositionSequence {

  /** Construct the sequence. */
  public A354994() {
    super(1, 1, new A354993(), Z.ONE::equals);
  }
}

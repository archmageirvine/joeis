package irvine.oeis.a306;

import irvine.math.z.Z;
import irvine.oeis.FiniteSequence;
import irvine.oeis.IntersectionSequence;
import irvine.oeis.a001.A001694;
import irvine.oeis.a002.A002093;

/**
 * A306621 Highly abundant numbers that are powerful.
 * @author Georg Fischer
 * @author Gregory Morse
 */
public class A306621 extends FiniteSequence {

  /** Construct the sequence. */
  public A306621() {
    super(1, FINITE, new int[0]);
    // Alaoglu and Erdos proved that the intersection ends at 7200.
    final IntersectionSequence seq = new IntersectionSequence(new A001694(), new A002093());
    Z term;
    do {
      term = seq.next();
      add(term);
    } while (term.compareTo(7200) < 0);
  }
}

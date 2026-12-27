package irvine.oeis.a329;

import irvine.oeis.FiniteSequence;
import irvine.oeis.IntersectionSequence;
import irvine.oeis.a000.A000124;
import irvine.oeis.a000.A000125;

/**
 * A329418 Lazy caterer's numbers (A000124) that are also cake numbers (A000125).
 * @author Sean A. Irvine
 * @author Gregory Morse
 */
public class A329418 extends FiniteSequence {

  /** Construct the sequence. */
  public A329418() {
    super(1, FINITE, new int[0]);
    // Rayhan Ahmed's completeness result in A329418.
    final IntersectionSequence seq = new IntersectionSequence(new A000124(), new A000125());
    for (int k = 0; k < 5; ++k) {
      add(seq.next());
    }
  }
}

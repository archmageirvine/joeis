package irvine.oeis.a332;

import irvine.math.z.Z;
import irvine.oeis.FiniteSequence;

/**
 * A332440 Three-column array read by rows: the sequence of 14 triples of the positions of the numbers 0 to 13 in sequence A332439.
 * @author Georg Fischer, Gregory Morse
 */
public class A332440 extends FiniteSequence {

  /** Construct the sequence. */
  public A332440() {
    super(0, FINITE, new Z[0]);
    final Z[] path = new A332439().getInitTerms();
    for (int k = 0; k < 14; ++k) {
      for (int j = 0; j < path.length; ++j) {
        if (path[j].intValue() == k) {
          add(Z.valueOf(j));
        }
      }
    }
  }
}

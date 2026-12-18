package irvine.oeis.a189;

import irvine.oeis.SetDifferenceSequence;
import irvine.oeis.a004.A004394;
import irvine.oeis.a004.A004490;

/**
 * A189228 Superabundant numbers (A004394) that are not colossally abundant (A004490).
 * @author Georg Fischer
 */
public class A189228 extends SetDifferenceSequence {

  /** Construct the sequence. */
  public A189228() {
    super(1, new A004394(), new A004490());
  }
}

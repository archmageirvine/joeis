package irvine.oeis.a325;

import irvine.oeis.AdjacentPartCompositions;

/**
 * A325589 Number of compositions of n whose circular differences are all 1 or -1.
 * @author Gregory Morse
 */
public class A325589 extends AdjacentPartCompositions {

  /** Construct the sequence. */
  public A325589() {
    super(1, Rule.UNIT_STEP, Shape.CIRCULAR);
  }
}

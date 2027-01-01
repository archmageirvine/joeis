package irvine.oeis.a401;

import irvine.oeis.recur.HolonomicRecurrence;

/**
 * A401512 Denominators of continued fraction convergents to A226771.
 * @author Gregory Morse
 */
public class A401512 extends HolonomicRecurrence {

  /** Construct the sequence. */
  public A401512() {
    super(1, "[[0],[2],[0,1,1],[-2]]", "[1,3]", 0);
  }
}

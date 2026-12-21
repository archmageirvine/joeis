package irvine.oeis.a350;

import irvine.math.z.Z;
import irvine.oeis.recur.EarlierTermRecurrence;

/**
 * A350652 a(n) is where the chosen card needs to be placed in a deck of 2n cards when performing "Persistimis Possessiamo" trick.
 * @author Gregory Morse
 */
public class A350652 extends EarlierTermRecurrence {

  /** Construct the sequence. */
  public A350652() {
    super(1, new long[] {2}, (n, a) -> Z.valueOf(n + 1).subtract(a.apply(n / 2)).multiply2());
  }
}

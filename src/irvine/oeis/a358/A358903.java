package irvine.oeis.a358;

import irvine.math.function.Functions;

/**
 * A358903 Number of integer partitions of n whose parts have all different numbers of distinct prime factors (A001221).
 * @author Gregory Morse
 */
public class A358903 extends A358901 {

  /** Construct the sequence. */
  public A358903() {
    super(k -> Functions.OMEGA.i(k));
  }
}

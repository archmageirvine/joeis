package irvine.oeis.a222;

import irvine.math.z.Z;
import irvine.oeis.CollatzStatistic;

/**
 * A222597 Number of terms of the Collatz (3x+1) trajectory of n that are greater than n.
 * @author Gregory Morse
 */
public class A222597 extends CollatzStatistic {

  /** Construct the sequence. */
  public A222597() {
    super(orbit -> Z.valueOf(orbit.stream().filter(x -> x.compareTo(orbit.get(0)) > 0).count()));
  }
}

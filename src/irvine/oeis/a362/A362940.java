package irvine.oeis.a362;

import irvine.math.z.Z;
import irvine.oeis.CollatzStatistic;

/**
 * A362940 Consider the Collatz trajectory from n to 1, assuming the Collatz conjecture is true. Then a(n) = number of terms in the trajectory that are greater than 1 and congruent to 1 mod 3. If n never reaches 1, set a(n) = -1.
 * @author Gregory Morse
 */
public class A362940 extends CollatzStatistic {

  /** Construct the sequence. */
  public A362940() {
    super(orbit -> Z.valueOf(orbit.stream().filter(k -> !k.isOne() && k.mod(3) == 1).count()));
  }
}

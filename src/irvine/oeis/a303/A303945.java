package irvine.oeis.a303;

import irvine.math.partition.PrimeIndexProfiles;
import irvine.oeis.a007.A007916;
import irvine.oeis.partition.PrimeIndexRows;

/**
 * A303945 Triangle whose n-th row lists the multiset of prime indices of the n-th number that is not a perfect power A007916(n).
 * @author Gregory Morse
 */
public class A303945 extends PrimeIndexRows {
  /** Construct the sequence. */
  public A303945() {
    super(1, new A007916(), PrimeIndexProfiles::parts);
  }
}

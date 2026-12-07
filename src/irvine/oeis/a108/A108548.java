package irvine.oeis.a108;

import irvine.factor.util.PrimeShiftFactors;
import irvine.oeis.transform.PrimeShiftPermutation;

/**
 * A108548 Fully multiplicative with a(prime(j)) = A108546(j), where A108546 is the lexicographically earliest permutation of primes such that after 2 the forms 4*k+1 and 4*k+3 alternate, and prime(j) is the j-th prime in A000040.
 * permutation of primes such that after 2 the forms 4*k+1 and 4*k+3 alternate, and prime(j) is the j-th prime in
 * A000040.
 * @author Gregory Morse
 */
public class A108548 extends PrimeShiftPermutation {

  /** Construct the sequence. */
  public A108548() {
    super(new PrimeShiftFactors(true), false);
  }
}

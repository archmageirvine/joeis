package irvine.oeis.a258;

import irvine.math.z.Z;
import irvine.oeis.LambdaSequence;

/**
 * A258996 Permutation of the positive integers: this permutation transforms the enumeration system of positive irreducible fractions A002487/A002487' (Calkin-Wilf) into the enumeration system A162911/A162912 (Drib), and vice versa.
 * @author Gregory Morse
 */
public class A258996 extends LambdaSequence {

  /** Construct the sequence. */
  public A258996() {
    super(1, n -> Z.valueOf(n ^ ((Long.highestOneBit(n) - 1) & 0xAAAAAAAAAAAAAAAAL)));
  }
}

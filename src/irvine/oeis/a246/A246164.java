package irvine.oeis.a246;

import irvine.oeis.a193.A193231;
import irvine.oeis.transform.DirectTransformSequence;

/**
 * A246164 Permutation of natural numbers: a(1) = 1, a(A065621(n)) = A014580(a(n-1)), a(A048724(n)) = A091242(a(n)), where A065621(n) and A048724(n) are the reversing binary representation of n and -n, respectively, and A014580 resp. A091242 are the binary coded irreducible resp. reducible polynomials over GF(2).
 * where A065621(n) and A048724(n) are the reversing binary representation of n and -n, respectively, and A014580
 * resp. A091242 are the binary coded irreducible resp. reducible polynomials over GF(2).
 * @author Gregory Morse
 */
public class A246164 extends DirectTransformSequence {

  /** Construct the sequence. */
  public A246164() {
    super(1, new A246202(), new A193231());
  }
}

package irvine.oeis.a348;

import irvine.math.function.Functions;
import irvine.math.z.Z;
import irvine.oeis.MultiplicativeSequence;

/**
 * A348746 Fully multiplicative with a(2) = 3, a(3) = 5, a(A002144(n)) = A002144(1+n) and a(A002145(1+n)) = a(A002145(1+n)) for all n &gt;= 1, where A002144 and A002145 give the primes of the form 4k+1 and 4k+3 respectively.
 * @author Gregory Morse
 */
public class A348746 extends MultiplicativeSequence {

  private static Z shift(final Z p, final int modulus, final int residue, final boolean reverse) {
    // The 4k+1 chain begins 2, 3, 5; the 3k+2 chain starts at 2.
    if (p.equals(Z.TWO)) {
      return reverse ? Z.ONE : modulus == 4 ? Z.THREE : Z.FIVE;
    }
    if (modulus == 4) {
      if (p.equals(Z.THREE)) {
        return reverse ? Z.TWO : Z.FIVE;
      }
      if (reverse && p.equals(Z.FIVE)) {
        return Z.THREE;
      }
    }
    if (p.mod(modulus) != residue) {
      return p;
    }
    Z q = p;
    do {
      q = reverse ? Functions.PREV_PRIME.z(q) : Functions.NEXT_PRIME.z(q);
    } while (q.mod(modulus) != residue);
    return q;
  }

  /**
   * Shift primes along a residue class, fixing the other primes.
   * @param modulus 4 or 3
   * @param residue 1 or 2, respectively
   * @param reverse whether to move towards smaller primes
   */
  protected A348746(final int modulus, final int residue, final boolean reverse) {
    super(1, (p, e) -> shift(p, modulus, residue, reverse).pow(e));
  }

  /** Construct the sequence. */
  public A348746() {
    this(4, 1, false);
  }
}

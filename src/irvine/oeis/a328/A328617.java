package irvine.oeis.a328;

import irvine.math.z.Z;
import irvine.oeis.MultiplicativeSequence;

/**
 * A328617 Multiplicative with a(p^e) = p^e, if e = 0 mod p, otherwise a(p^e) = p^((p*floor(e/p)) + A124223(A000720(p),e mod p)).
 * @author Gregory Morse
 */
public class A328617 extends MultiplicativeSequence {

  /** Construct the sequence. */
  public A328617() {
    super(1, (p, e) -> {
      final Z remainder = Z.valueOf(e).mod(p);
      return remainder.isZero() ? p.pow(e) : p.pow(Z.valueOf(e).subtract(remainder).add(remainder.modInverse(p)));
    });
  }
}

package irvine.oeis.a112;

import irvine.math.z.Z;
import irvine.oeis.MultiplicativeSequence;

/**
 * A112622 If p^b(p,n) is the highest power of the prime p dividing n, then a(n) = product_{p|n} b(p,n)^b(p,n).
 * @author Gregory Morse
 */
public class A112622 extends MultiplicativeSequence {

  /** Construct the sequence. */
  public A112622() {
    super(1, (p, e) -> Z.valueOf(e).pow(e));
  }
}

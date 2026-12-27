package irvine.oeis.a292;

import irvine.math.z.Z;
import irvine.oeis.CachedSequence;
import irvine.oeis.a285.A285712;

/**
 * A292590 a(1) = 0; and for n &gt; 1, a(n) = 2*a(A285712(n)) + [0 == (n mod 3)].
 * @author Gregory Morse
 */
public class A292590 extends CachedSequence {

  protected A292590(final int residue, final A285712 parent) {
    super(1, (self, n) -> {
      if (n.isOne()) {
        return Z.ZERO;
      }
      if (residue == 1 && n.equals(Z.TWO)) {
        return Z.ONE;
      }
      return self.a(parent.a(n)).multiply2().add(n.mod(3) == residue ? 1 : 0);
    });
  }

  /** Construct the sequence. */
  public A292590() {
    this(0, new A285712());
  }
}

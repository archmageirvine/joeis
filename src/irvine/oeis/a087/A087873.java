package irvine.oeis.a087;

import java.util.ArrayList;

import irvine.math.z.Z;
import irvine.oeis.DirectSequence;
import irvine.oeis.Sequence1;
import irvine.oeis.a188.A188163;

/**
 * A087873 a(n)=a(a(n-1))+a(n-a(n-1)) p(a(n))=n, b(n)=p(p(n-1))+a(n-a(n-1)).
 * @author Gregory Morse
 */
public class A087873 extends Sequence1 {

  private final DirectSequence mP = DirectSequence.create(1, new A188163());
  private final ArrayList<Z> mA = new ArrayList<>();

  @Override
  public Z next() {
    final int n = mA.size() + 1;
    if (n <= 2) {
      mA.add(Z.ONE);
      return Z.ONE;
    }
    // As in the BASIC program, q1(0) = 1 and unwritten cells are zero.
    final Z k = mA.get(n - 2).subtract(n).abs();
    final Z t = k.isZero() ? Z.ONE : k.compareTo(n) >= 0 ? Z.ZERO : mA.get(k.intValueExact() - 1);
    final Z term = mP.a(mP.a(n - 1)).add(t);
    mA.add(term);
    return term;
  }
}

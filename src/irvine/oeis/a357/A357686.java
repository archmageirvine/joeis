package irvine.oeis.a357;

import irvine.factor.factor.Jaguar;
import irvine.math.z.Z;
import irvine.oeis.FilterSequence;
import irvine.oeis.a013.A013929;

/**
 * A357686 Nonsquarefree numbers k such that A293228(k) &gt; k.
 * @author Gregory Morse
 */
public class A357686 extends FilterSequence {

  /** Construct the sequence. */
  public A357686() {
    super(1, new A013929(), n -> {
      Z sum = Z.ONE;
      for (final Z p : Jaguar.factor(n).toZArray()) {
        sum = sum.multiply(p.add(1));
      }
      return sum.compareTo(n) > 0;
    });
  }
}

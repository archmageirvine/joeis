package irvine.oeis.a087;

import irvine.math.function.Functions;
import irvine.oeis.transform.SimpleTransformSequence;

/**
 * A087994 Integer values of quotients arising in A087993. The quotient is (n+rev(n))/abs(n-rev(n)).
 * @author Sean A. Irvine
 */
public class A087994 extends SimpleTransformSequence {

  /** Construct the sequence. */
  public A087994() {
    super(1, new A087993(), k -> {
      final long r = Functions.REVERSE.l(k);
      return k.add(r).divide(k.subtract(r).abs());
    });
  }
}


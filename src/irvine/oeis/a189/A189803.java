package irvine.oeis.a189;

import irvine.math.function.Functions;
import irvine.math.z.Z;
import irvine.oeis.FilterSequence;
import irvine.oeis.a002.A002808;

/**
 * A189803 Composite numbers m such that m'' = m'-1, where m' and m'' are the first and the second arithmetic derivatives of m.
 * @author Gregory Morse
 */
public class A189803 extends FilterSequence {

  /** Construct the sequence. */
  public A189803() {
    super(1, new A002808(), k -> {
      final Z d = Functions.ARD.z(k);
      return Functions.ARD.z(d).equals(d.subtract(1));
    });
  }
}

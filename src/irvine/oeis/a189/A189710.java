package irvine.oeis.a189;

import irvine.math.function.Functions;
import irvine.math.z.Z;
import irvine.oeis.FilterNumberSequence;

/**
 * A189710 Numbers m such that m'' = m'-1 where m' and m'' are respectively the first and the second arithmetic derivative of m (A003415).
 * @author Gregory Morse
 */
public class A189710 extends FilterNumberSequence {

  /** Construct the sequence. */
  public A189710() {
    super(1, 2, n -> {
      final Z d = Functions.ARD.z(n);
      return Functions.ARD.z(d).equals(d.subtract(1));
    });
  }
}

package irvine.oeis.a229;

import irvine.math.function.Functions;
import irvine.math.z.Z;
import irvine.oeis.FilterSequence;
import irvine.oeis.a000.A000027;

/**
 * A229153 Numbers of the form c * m^2, where m &gt; 0 and c is composite and squarefree.
 * @author Gregory Morse
 */
public class A229153 extends FilterSequence {

  /** Construct the sequence. */
  public A229153() {
    super(1, new A000027(), n -> {
      final Z c = Functions.CORE.z(n);
      return !c.isOne() && !c.isProbablePrime();
    });
  }
}

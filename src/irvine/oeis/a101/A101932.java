package irvine.oeis.a101;

import irvine.math.function.Functions;
import irvine.math.z.Z;
import irvine.oeis.FilterSequence;
import irvine.oeis.a000.A000027;

/**
 * A101932 Numbers n with omega(n) equal to omega(n-1) and omega (n+1).
 * @author Gregory Morse
 */
public class A101932 extends FilterSequence {

  /** Construct the sequence. */
  public A101932() {
    super(1, new A000027(), n -> n.compareTo(Z.ONE) > 0 && Functions.OMEGA.i(n) == Functions.OMEGA.i(n.subtract(1)) && Functions.OMEGA.i(n) == Functions.OMEGA.i(n.add(1)));
  }
}

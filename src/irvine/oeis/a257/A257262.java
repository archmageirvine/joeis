package irvine.oeis.a257;

import java.util.List;

import irvine.math.z.Z;
import irvine.math.z.ZUtils;
import irvine.oeis.FilterSequence;
import irvine.oeis.a000.A000027;

/**
 * A257262 Numbers such that the least missing nonzero digit (A257079) in their factorial base representation is 2.
 * @author Gregory Morse
 */
public class A257262 extends FilterSequence {

  /** Construct the sequence. */
  public A257262() {
    super(1, new A000027(), n -> matches(ZUtils.factorialBaseList(n)));
  }

  private static boolean matches(final List<Z> digits) {
    return !digits.contains(Z.TWO) && digits.contains(Z.ONE);
  }
}

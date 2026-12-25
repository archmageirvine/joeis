package irvine.oeis.a257;

import irvine.math.z.Z;
import irvine.math.z.ZUtils;
import irvine.oeis.FilterSequence;
import irvine.oeis.a000.A000027;

/**
 * A257692 Numbers such that the smallest nonzero digit present (A257679) in their factorial base representation is 2.
 * @author Gregory Morse
 */
public class A257692 extends FilterSequence {

  /** Construct the sequence. */
  public A257692() {
    super(1, new A000027(), n -> ZUtils.factorialBaseList(n).stream().filter(d -> !d.isZero()).min(Z::compareTo).orElse(Z.ZERO).equals(Z.valueOf(2)));
  }
}

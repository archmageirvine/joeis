package irvine.oeis.a256;

import irvine.math.z.Z;
import irvine.math.z.ZUtils;
import irvine.oeis.FilterSequence;
import irvine.oeis.a001.A001477;

/**
 * A256450 Numbers that have at least one 1-digit in their factorial base representation (A007623).
 * @author Gregory Morse
 */
public class A256450 extends FilterSequence {

  /** Construct the sequence. */
  public A256450() {
    super(0, new A001477(), n -> ZUtils.factorialBaseList(n).contains(Z.ONE));
  }
}

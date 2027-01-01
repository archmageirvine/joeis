package irvine.oeis.a281;

import irvine.math.function.Functions;
import irvine.oeis.FilterSequence;
import irvine.oeis.a000.A000027;

/**
 * A281702 Numbers k such that A001221(k) = A001221(A000326(k)).
 * @author Gregory Morse
 */
public class A281702 extends FilterSequence {

  /** Construct the sequence. */
  public A281702() {
    super(1, new A000027(), n -> Functions.OMEGA.i(n) == Functions.OMEGA.i(n.multiply(n.multiply(3).subtract(1)).divide2()));
  }
}

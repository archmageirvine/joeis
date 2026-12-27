package irvine.oeis.a300;

import irvine.math.function.Functions;
import irvine.oeis.a362.A362077;

/**
 * A300813 a(n) is the smallest multiple of A001414(a(n-1)) not yet seen in the sequence; a(1)=2.
 * @author Gregory Morse
 */
public class A300813 extends A362077 {

  /** Construct the sequence. */
  public A300813() {
    super(Functions.SOPFR, 2);
  }
}

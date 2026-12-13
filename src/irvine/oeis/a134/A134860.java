package irvine.oeis.a134;

import irvine.math.z.Zeckendorf;
import irvine.oeis.FilterSequence;
import irvine.oeis.a000.A000027;

/**
 * A134860 Wythoff AAB numbers; also, Fib101 numbers: those n for which the Zeckendorf expansion A014417(n) ends with 1,0,1.
 * @author Gregory Morse
 */
public class A134860 extends FilterSequence {

  /** Construct the sequence. */
  public A134860() {
    super(1, new A000027(), n -> Zeckendorf.encode(n).mod(8) == 5);
  }
}

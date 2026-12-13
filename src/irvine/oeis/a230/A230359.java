package irvine.oeis.a230;

import irvine.math.z.QuadraticFibonacci;
import irvine.oeis.FilterSequence;
import irvine.oeis.a000.A000040;

/**
 * A230359 Prime numbers p such that their Fibonacci entry points are less than p+1.
 * @author Gregory Morse
 */
public class A230359 extends FilterSequence {

  /** Construct the sequence. */
  public A230359() {
    super(1, new A000040(), p -> QuadraticFibonacci.primeRank(1, p).compareTo(p.add(1)) < 0);
  }
}

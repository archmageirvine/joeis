package irvine.oeis.a303;

import irvine.math.function.Functions;
import irvine.math.z.InverseEuler;
import irvine.oeis.FilterSequence;
import irvine.oeis.a002.A002202;

/**
 * A303746 Totients t for which {x: phi(x)=t} share the same largest prime factor.
 * @author Gregory Morse
 */
public class A303746 extends FilterSequence {

  /** Construct the sequence. */
  public A303746() {
    super(1, new A002202(), t -> InverseEuler.inversePhi(t).stream().map(Functions.GPF::z).distinct().limit(2).count() == 1);
  }
}

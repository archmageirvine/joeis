package irvine.oeis.a331;

import irvine.math.function.Functions;
import irvine.math.z.Z;
import irvine.math.z.Zeckendorf;
import irvine.oeis.FilterSequence;
import irvine.oeis.a094.A094202;

/**
 * A331192 Numbers whose Zeckendorf representation (A014417) and dual Zeckendorf representation (A104326) are both palindromic.
 * @author Gregory Morse
 */
public class A331192 extends FilterSequence {

  /** Construct the sequence. */
  public A331192() {
    super(1, new A094202(), n -> {
      final Z word = Zeckendorf.dual(n);
      return word.equals(Functions.REVERSE.z(2, word));
    });
  }
}

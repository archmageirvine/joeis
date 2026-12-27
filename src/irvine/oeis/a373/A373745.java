package irvine.oeis.a373;

import irvine.math.function.Functions;
import irvine.oeis.LambdaSequence;
import irvine.oeis.a374.A374176;

/**
 * A373745 Maximum length of a run of alternating bits in the base-2 representation of prime(n).
 * @author Gregory Morse
 */
public class A373745 extends LambdaSequence {

  /** Construct the sequence. */
  public A373745() {
    super(1, n -> A374176.changes(Functions.PRIME.l(n)).add(1));
  }
}

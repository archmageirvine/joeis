package irvine.oeis.a393;

import irvine.oeis.Combiner;
import irvine.oeis.PrependSequence;
import irvine.oeis.a370.A370124;
import irvine.oeis.a391.A391844;

/**
 * A393064 a(n) = 1 if A020639(n') = A053669(n) and A053669(n') = A020639(n), otherwise 0, where n' stands for arithmetic derivative, A020639 returns the least prime factor of its argument, and A053669 is the least prime not dividing its argument.
 * @author Gregory Morse
 */
public class A393064 extends Combiner {

  /** Construct the sequence. */
  public A393064() {
    super(0, new A370124(), new PrependSequence(new A391844(), 0), MULTIPLY);
  }
}

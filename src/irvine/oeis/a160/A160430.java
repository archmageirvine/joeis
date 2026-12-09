package irvine.oeis.a160;

import irvine.oeis.Combiner;
import irvine.oeis.a170.A170884;

/**
 * A160430 The 3-D toothpick sequence A160160, but using toothpicks of length 4; a(n) is the number of nodes occupied after n steps.
 * occupied after n steps.
 * @author Gregory Morse
 */
public class A160430 extends Combiner {

  /** Construct the sequence. */
  public A160430() {
    super(new A170884(), new A160160(), (a, b) -> a.add(b.multiply2()));
  }
}

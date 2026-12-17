package irvine.oeis.a317;

import irvine.oeis.MatulaBranchSequence;
import java.util.Arrays;

/**
 * A317710 Uniform tree numbers. Matula-Goebel numbers of uniform rooted trees.
 * @author Gregory Morse
 */
public class A317710 extends MatulaBranchSequence {

  /** Construct the sequence. */
  public A317710() {
    super(v -> Arrays.stream(multiplicities(v)).distinct().count() <= 1);
  }
}

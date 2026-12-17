package irvine.oeis.a317;

import irvine.oeis.MatulaBranchSequence;
import java.util.Arrays;

/**
 * A317717 Uniform relatively prime tree numbers. Matula-Goebel numbers of uniform relatively prime rooted trees.
 * @author Gregory Morse
 */
public class A317717 extends MatulaBranchSequence {

  /** Construct the sequence. */
  public A317717() {
    super(v -> v.outdegree() <= 1 || (coprime(v) && Arrays.stream(multiplicities(v)).distinct().count() == 1));
  }
}

package irvine.oeis.a243;

import irvine.oeis.BinaryStepPatternOccurrences;

/**
 * A243775 Number of Dyck paths of semilength n having exactly six (possibly overlapping) occurrences of the consecutive step pattern given by the binary expansion of n, where 1=U=(1,1) and 0=D=(1,-1).
 * @author Gregory Morse
 */
public class A243775 extends BinaryStepPatternOccurrences {

  /** Construct the sequence. */
  public A243775() {
    super(10, 6, true);
  }
}

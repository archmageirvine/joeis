package irvine.oeis.a126;

import irvine.oeis.a034.A034927;

/**
 * A126767 Map the sentence "What is the next number in this sequence?" to numbers by translating each letter to its position in the alphabet (a -&gt; 1, b -&gt; 2, ..., z -&gt; 26) and then adding the numbers corresponding to the letters in each word.
 * @author Georg Fischer
 * @author Gregory Morse
 */
public class A126767 extends A034927 {

  /** Construct the sequence. */
  public A126767() {
    super(true);
  }
}
